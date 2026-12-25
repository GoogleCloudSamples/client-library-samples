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

package com.google.cloud.security.privateca.v1;

// [START privateca_v1_certificateauthorityservice_certificatetemplates_list]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.security.privateca.v1.CertificateAuthorityServiceClient;
import com.google.cloud.security.privateca.v1.CertificateTemplate;
import com.google.cloud.security.privateca.v1.LocationName;
import java.io.IOException;

public class ListCertificateTemplates {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    listCertificateTemplates(projectId, locationId);
  }

  public static void listCertificateTemplates(String projectId, String locationId)
      throws Exception {
    try (CertificateAuthorityServiceClient client = CertificateAuthorityServiceClient.create()) {
      String parent = LocationName.of(projectId, locationId).toString();

      for (CertificateTemplate certificateTemplate :
          client.listCertificateTemplates(parent).iterateAll()) {
        System.out.println("Certificate template: " + certificateTemplate.getName());
      }
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ListCertificateTemplates request failed for location %s in project %s: %s",
              locationId, projectId, e.getMessage()));
    }
  }
}
// [END privateca_v1_certificateauthorityservice_certificatetemplates_list]