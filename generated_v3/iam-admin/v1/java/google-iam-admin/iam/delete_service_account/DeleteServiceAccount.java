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

package com.google.cloud.iam.admin.v1;

// [START iam-admin_v1_iam_serviceaccount_delete]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.iam.admin.v1.IAMClient;
import java.io.IOException;

public class DeleteServiceAccount {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String serviceAccountId = "example-service-account-id";
    deleteServiceAccount(projectId, serviceAccountId);
  }

  public static void deleteServiceAccount(String projectId, String serviceAccountId) throws Exception {
    // Construct the service account resource name.
    String name = String.format("projects/%s/serviceAccounts/%s", projectId, serviceAccountId);

    try (IAMClient client = IAMClient.create()) {
      client.deleteServiceAccount(name);
      System.out.println("Deleted service account: " + name);
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the service account exists and the ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: DeleteServiceAccount request failed for service account %s in project %s: %s",
              serviceAccountId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize IAMClient: " + e.getMessage());
    }
  }
}
// [END iam-admin_v1_iam_serviceaccount_delete]