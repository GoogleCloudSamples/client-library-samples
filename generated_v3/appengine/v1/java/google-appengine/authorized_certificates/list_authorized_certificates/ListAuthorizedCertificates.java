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

package com.google.appengine.v1;

// [START appengine_v1_authorizedcertificates_authorizedcertificates_list]
import com.google.api.gax.rpc.ApiException;
import com.google.appengine.v1.AuthorizedCertificate;
import com.google.appengine.v1.AuthorizedCertificatesClient;
import com.google.appengine.v1.ListAuthorizedCertificatesRequest;
import java.io.IOException;

public class ListAuthorizedCertificates {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    listAuthorizedCertificates(projectId);
  }

  public static void listAuthorizedCertificates(String projectId) throws Exception {
    // Initialize client that will be used to send requests. This client only needs to be created
    // once, and can be reused for multiple requests.
    try (AuthorizedCertificatesClient client = AuthorizedCertificatesClient.create()) {
      String parent = "apps/" + projectId;
      ListAuthorizedCertificatesRequest request =
          ListAuthorizedCertificatesRequest.newBuilder().setParent(parent).build();

      for (AuthorizedCertificate certificate :
          client.listAuthorizedCertificates(request).iterateAll()) {
        System.out.println("Certificate ID: " + certificate.getId());
        System.out.println("Certificate Name: " + certificate.getName());
        System.out.println("Display Name: " + certificate.getDisplayName());
      }
    } catch (ApiException e) {
      System.err.println(
          "Error: ListAuthorizedCertificates request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    } catch (IOException e) {
      System.err.println(
          "Error: Failed to create AuthorizedCertificatesClient: " + e.getMessage());
    }
  }
}
// [END appengine_v1_authorizedcertificates_authorizedcertificates_list]