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

package com.google.cloud.networksecurity.v1beta1;

// [START networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.networksecurity.v1beta1.DnsThreatDetector;
import com.google.cloud.networksecurity.v1beta1.DnsThreatDetectorServiceClient;
import java.io.IOException;

public class GetDnsThreatDetector {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String dnsThreatDetectorId = "example-dns-threat-detector-id";
    getDnsThreatDetector(projectId, locationId, dnsThreatDetectorId);
  }

  public static void getDnsThreatDetector(
      String projectId, String locationId, String dnsThreatDetectorId) throws Exception {
    try (DnsThreatDetectorServiceClient client = DnsThreatDetectorServiceClient.create()) {
      String name =
          String.format(
              "projects/%s/locations/%s/dnsThreatDetectors/%s",
              projectId, locationId, dnsThreatDetectorId);

      DnsThreatDetector response = client.getDnsThreatDetector(name);
      System.out.println("Retrieved DNS threat detector: " + response.getName());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the resource exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetDnsThreatDetector request failed for DNS threat detector %s in project %s and location %s: %s",
              dnsThreatDetectorId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create DnsThreatDetectorServiceClient: %s", e.getMessage()));
    }
  }
}
// [END networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_get]