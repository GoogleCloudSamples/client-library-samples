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

// [START iam-admin_v1_iam_serviceaccounts_list]
package com.google.cloud.iam.admin.v1;

import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.ServiceAccount;
import java.io.IOException;

public class ListServiceAccounts {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    listServiceAccounts(projectId);
  }

  public static void listServiceAccounts(String projectId) throws IOException {
    try (IAMClient client = IAMClient.create()) {
      String name = String.format("projects/%s", projectId);
      for (ServiceAccount serviceAccount : client.listServiceAccounts(name).iterateAll()) {
        System.out.println("Name: " + serviceAccount.getName());
        System.out.println("Email: " + serviceAccount.getEmail());
        System.out.println("Display Name: " + serviceAccount.getDisplayName());
      }
    }
  }
}
// [END iam-admin_v1_iam_serviceaccounts_list]