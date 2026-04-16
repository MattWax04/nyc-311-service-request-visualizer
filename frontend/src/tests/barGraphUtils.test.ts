// This test file is used to test the barGraphUtils.ts file
import { formatComplaintCounts, formatComplaintLabel } from "../components/barGraphUtils";

declare const test: (name: string, fn: () => void) => void;
declare const expect: any;

test("formatComplaintCounts maps API object into complaint rows", () => {
  const apiData: Record<string, number> = {
    Noise: 10,
    Heat: 4,
  };

  const complaints = formatComplaintCounts(apiData);

  expect(complaints).toEqual([
    { complaint: "Noise", count: 10 },
    { complaint: "Heat", count: 4 },
  ]);
});

test("formatComplaintCounts filters entries with NaN count", () => {
  const apiData: Record<string, number> = {
    Noise: 10,
    InvalidCount: Number.NaN,
  };

  const complaints = formatComplaintCounts(apiData);

  expect(complaints.length).toBe(1);
  expect(complaints[0]).toEqual({ complaint: "Noise", count: 10 });
});

test("formatComplaintLabel truncates long complaint names", () => {
  const label = formatComplaintLabel("Very long complaint name here");

  expect(label).toBe("Very long compl...");
});

test("formatComplaintLabel keeps short complaint names unchanged", () => {
  const label = formatComplaintLabel("Noise");

  expect(label).toBe("Noise");
});
