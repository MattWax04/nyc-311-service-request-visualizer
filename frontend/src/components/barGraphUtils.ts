export type Complaint = {
  complaint: string;
  count: number;
};

export function formatComplaintCounts(data: Record<string, number>): Complaint[] {
  const formattedComplaints: Complaint[] = [];

  for (const complaintName in data) {
    if (!Object.prototype.hasOwnProperty.call(data, complaintName)) {
      continue;
    }

    const countValue = data[complaintName];
    formattedComplaints.push({
      complaint: complaintName,
      count: countValue,
    });
  }

  return formattedComplaints.filter(
    (c) => c.complaint != null && c.count != null && !Number.isNaN(c.count)
  );
}

export function formatComplaintLabel(value: string, maxLength = 15): string {
  return value.length > maxLength ? `${value.substring(0, maxLength)}...` : value;
}
