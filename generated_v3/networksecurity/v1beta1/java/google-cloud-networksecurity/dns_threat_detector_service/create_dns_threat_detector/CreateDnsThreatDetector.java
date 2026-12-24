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

// [START networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_create]
import com.google.cloud.networksecurity.v1beta1.CreateDnsThreatDetectorRequest;
import com.google.cloud.networksecurity.v1beta1.DnsThreatDetector;
import com.google.cloud.networksecurity.v1beta1.DnsThreatDetectorServiceClient;
import java.io.IOException;

public class CreateDnsThreatDetector {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String locationId = "global";
    String dnsThreatDetectorId = "example-dns-threat-detector-id";
    createDnsThreatDetector(projectId, locationId, dnsThreatDetectorId);
  }

  /** Creates a DNS threat detector in the specified project and location. */
  public static void createDnsThreatDetector(
      String projectId, String locationId, String dnsThreatDetectorId) throws IOException {
    try (DnsThreatDetectorServiceClient client = DnsThreatDetectorServiceClient.create()) {
      String parent = String.format("projects/%s/locations/%s", projectId, locationId);
      DnsThreatDetector dnsThreatDetector =
          DnsThreatDetector.newBuilder()
              .setProvider(DnsThreatDetector.Provider.INFOBLOX)
              .build();

      CreateDnsThreatDetectorRequest request =
          CreateDnsThreatDetectorRequest.newBuilder()
              .setParent(parent)
              .setDnsThreatDetectorId(dnsThreatDetectorId)
              .setDnsThreatDetector(dnsThreatDetector)
              .build();

      DnsThreatDetector response = client.createDnsThreatDetector(request);
      System.out.println("Created DNS threat detector: " + response.getName());
      if (response.hasCreateTime()) {
        System.out.println("Creation date: " + response.getCreateTime().getSeconds());
      }
      System.out.println("Provider: " + response.getProvider());
    }
  }
}
// [END networksecurity_v1beta1_dnsthreatdetectorservice_dnsthreatdetector_create]