export type Request = {
  id: number;
  latitude: number;
  longitude: number;
  zipcode?: number;
  problemDetail?: string;
  problemStatus?: string;


  problem_detail?: string;
  problem_status?: string;
};

export type ZipStatsEntry = {
  total: number;
  open: number;
  closed: number;
  categories: Record<string, number>;
  topCategory: string;
};

export const filterValidRequests = (data: Request[]): Request[] =>
  data.filter(
    (request) =>
      request.latitude != null &&
      request.longitude != null &&
      !Number.isNaN(request.latitude) &&
      !Number.isNaN(request.longitude)
  );

export const buildZipStats = (requests: Request[]): Record<string, ZipStatsEntry> => {
  const stats: Record<string, any> = {};

  requests.forEach((req: any) => {
    if (!req.zipcode) return;
    const zip = req.zipcode.toString();

    if (!stats[zip]) {
      stats[zip] = { total: 0, open: 0, closed: 0, categories: {} };
    }

    // Increment Total
    stats[zip].total += 1;

    // Grab the status and category, checking BOTH camelCase and snake_case
    // Then use .trim() to wipe out any invisible \r or spaces!
    const rawStatus = req.problemStatus || req.problem_status || "";
    const cleanStatus = rawStatus.trim();

    const rawCategory = req.problemDetail || req.problem_detail || "";
    const cleanCategory = rawCategory.trim();

    // Increment Status using the CLEANED text
    if (cleanStatus === "Open" || cleanStatus === "In Progress") {
      stats[zip].open += 1;
    } else if (cleanStatus === "Closed") {
      stats[zip].closed += 1;
    }

    // Count Categories
    if (cleanCategory) {
      stats[zip].categories[cleanCategory] = (stats[zip].categories[cleanCategory] || 0) + 1;
    }
  });

  // Figure out the "Top Category" for each ZIP code
  for (const zip in stats) {
    let topCat = "N/A";
    let maxCount = 0;
    for (const [cat, count] of Object.entries(stats[zip].categories)) {
      if ((count as number) > maxCount) {
        maxCount = count as number;
        topCat = cat;
      }
    }
    stats[zip].topCategory = topCat;
  }

  return stats;
};
