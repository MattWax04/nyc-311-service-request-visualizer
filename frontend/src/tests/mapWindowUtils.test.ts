// This test file is used to test the mapWindowUtils.ts file
import { buildZipStats, filterValidRequests, type Request } from "../components/mapWindowUtils";


declare const test: (name: string, fn: () => void) => void;

declare const expect: any;

const testRequests: Request[] = [
  // Adding random data to test the buildZipStats function
  { id: 1, latitude: 40.71, longitude: -74.0, zipcode: 10001, problemStatus: "Open", problemDetail: "Noise" },
  { id: 2, latitude: 40.72, longitude: -73.99, zipcode: 10001, problemStatus: "Closed", problemDetail: "Noise" },
  { id: 3, latitude: 40.73, longitude: -73.98, zipcode: 10001, problemStatus: "In Progress", problemDetail: "Loud Party" },
];

test("buildZipStats aggregates status counts by ZIP code", () => {
  const stats = buildZipStats(testRequests);

  expect(stats["10001"].total).toBe(3);
  expect(stats["10001"].open).toBe(2); 
  expect(stats["10001"].closed).toBe(1);
});

test("buildZipStats categorizes requests by top category", () => {
  const stats = buildZipStats(testRequests);

  // This will check if the categories are correct
  expect(stats["10001"].categories["Noise"]).toBe(2);
  expect(stats["10001"].categories["Loud Party"]).toBe(1);
  expect(stats["10001"].topCategory).toBe("Noise");
});

test("buildZipStats supports snake_case fields", () => {
  const snakeCaseRequests: Request[] = [
    {
      id: 8,
      latitude: 40.7,
      longitude: -73.9,
      zipcode: 11211,
      problem_status: "Closed",
      problem_detail: " Heat ",
    },
    {
      id: 9,
      latitude: 40.71,
      longitude: -73.91,
      zipcode: 11211,
      problem_status: "Open",
      problem_detail: "Heat",
    },
  ];

  const stats = buildZipStats(snakeCaseRequests);

  // This will check if the closed, open, and categories are correct
  expect(stats["11211"].closed).toBe(1);
  expect(stats["11211"].open).toBe(1);
  expect(stats["11211"].categories["Heat"]).toBe(2);
});

test("buildZipStats handles requests without ZIP code", () => {
  const requestsWithoutZip = [
    ...testRequests,
    { id: 10, latitude: 40.69, longitude: -73.94, problemStatus: "Open", problemDetail: "Noise" },
  ] as Request[];

  const stats = buildZipStats(requestsWithoutZip);

  expect(stats["10001"].total).toBe(3);
  expect(stats["undefined"]).toBeUndefined();
});
