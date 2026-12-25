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

// [START iam-admin_v1_iam_serviceaccount_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.CreateServiceAccountRequest;
import com.google.iam.admin.v1.ServiceAccount;
import java.io.IOException;

public class CreateServiceAccount {

  public static void main(String[] args) throws IOException {
    String accountId = "example-account-id";
    String projectId = "example-project-id";
    createServiceAccount(accountId, projectId);
  }

  public static void createServiceAccount(String accountId, String projectId) throws IOException {
    try (IAMClient client = IAMClient.create()) {
      String name = "projects/" + projectId;
      ServiceAccount serviceAccount =
          ServiceAccount.newBuilder()
              .setDisplayName("Example Service Account")
              .setDescription("A service account created for demonstration purposes")
              .build();

      CreateServiceAccountRequest request =
          CreateServiceAccountRequest.newBuilder()
              .setName(name)
              .setAccountId(accountId)
              .setServiceAccount(serviceAccount)
              .build();

      ServiceAccount response = client.createServiceAccount(request);
      System.out.println("Created service account: " + response.getEmail());
    } catch (AlreadyExistsException e) {
      System.err.println("Error: Choose a unique account ID and retry: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          "Error: CreateServiceAccount request failed for account "
              + accountId
              + " in project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END iam-admin_v1_iam_serviceaccount_create]