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

package com.google.cloud.certificatemanager.v1;

// [START certificatemanager_v1_certificatemanager_certificatemapentries_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.certificatemanager.v1.CertificateManagerClient;
import com.google.cloud.certificatemanager.v1.CertificateMapEntry;
import com.google.cloud.certificatemanager.v1.CertificateMapName;
import java.io.IOException;

public class ListCertificateMapEntries {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "global";
    String certificateMapId = "example-certificate-map-id";
    listCertificateMapEntries(projectId, locationId, certificateMapId);
  }

  public static void listCertificateMapEntries(
      String projectId, String locationId, String certificateMapId) throws Exception {
    try (CertificateManagerClient client = CertificateManagerClient.create()) {
      String parent = CertificateMapName.of(projectId, locationId, certificateMapId).toString();

      for (CertificateMapEntry entry : client.listCertificateMapEntries(parent).iterateAll()) {
        System.out.println("Certificate map entry: " + entry.getName());
        if (!entry.getHostname().isEmpty()) {
          System.out.println("Hostname: " + entry.getHostname());
        }
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListCertificateMapEntries request failed for certificate map "
              + certificateMapId
              + " in location "
              + locationId
              + " and project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END certificatemanager_v1_certificatemanager_certificatemapentries_list]