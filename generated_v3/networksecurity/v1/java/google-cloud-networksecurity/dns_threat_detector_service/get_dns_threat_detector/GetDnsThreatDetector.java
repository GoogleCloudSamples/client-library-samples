// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package com.google.cloud.networksecurity.v1;

// [START networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_get]
import com.google.cloud.networksecurity.v1.DnsThreatDetector;
import com.google.cloud.networksecurity.v1.DnsThreatDetectorServiceClient;

public class GetDnsThreatDetector {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dnsThreatDetectorId = "example-dns-threat-detector-id";
    getDnsThreatDetector(projectId, locationId, dnsThreatDetectorId);
  }

  public static void getDnsThreatDetector(
      String projectId, String locationId, String dnsThreatDetectorId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (DnsThreatDetectorServiceClient client = DnsThreatDetectorServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dnsThreatDetectors/%s",
              projectId, locationId, dnsThreatDetectorId);

      DnsThreatDetector response = client.getDnsThreatDetector(name);
      System.out.println("Retrieved DNS Threat Detector: " + response.getName());
    }
  }
}
// [END networksecurity_v1_dnsthreatdetectorservice_dnsthreatdetector_get]