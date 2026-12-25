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

package com.google.cloud.accessapproval.v1;

// [START accessapproval_v1_accessapproval_accessapprovalserviceaccount_get]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.accessapproval.v1.AccessApprovalAdminClient;
import com.google.cloud.accessapproval.v1.AccessApprovalServiceAccount;

public class GetAccessApprovalServiceAccount {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    getAccessApprovalServiceAccount(projectId);
  }

  public static void getAccessApprovalServiceAccount(String projectId) throws Exception {
    try (AccessApprovalAdminClient client = AccessApprovalAdminClient.create()) {
      String name = String.format("projects/%s/serviceAccount", projectId);

      AccessApprovalServiceAccount serviceAccount = client.getAccessApprovalServiceAccount(name);

      System.out.println("Service Account Name: " + serviceAccount.getName());
      System.out.println("Service Account Email: " + serviceAccount.getAccountEmail());
    } catch (ApiException e) {
      System.err.println(
          "Error: Failed to retrieve Access Approval service account for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END accessapproval_v1_accessapproval_accessapprovalserviceaccount_get]