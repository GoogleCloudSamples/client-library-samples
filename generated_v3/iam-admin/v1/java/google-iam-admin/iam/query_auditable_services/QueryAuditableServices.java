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

// [START iam_admin_v1_iam_query_auditable_services]
package com.google.cloud.iam.admin.v1;

import com.google.cloud.iam.admin.v1.IAMClient;
import com.google.iam.admin.v1.QueryAuditableServicesRequest;
import com.google.iam.admin.v1.QueryAuditableServicesResponse;
import java.io.IOException;

public class QueryAuditableServices {

  public static void main(String[] args) throws IOException {
    // Specify the target resource using the full resource name format
    String fullResourceName = "//cloudresourcemanager.googleapis.com/projects/example-project-id";
    queryAuditableServices(fullResourceName);
  }

  // Queries the IAM auditable services for a given resource
  public static void queryAuditableServices(String fullResourceName) throws IOException {
    // Initialize the client using Application Default Credentials
    try (IAMClient client = IAMClient.create()) {
      QueryAuditableServicesRequest request =
          QueryAuditableServicesRequest.newBuilder()
              .setFullResourceName(fullResourceName)
              .build();

      QueryAuditableServicesResponse response = client.queryAuditableServices(request);
      for (QueryAuditableServicesResponse.AuditableService service : response.getServicesList()) {
        System.out.println("Auditable service: " + service.getName());
      }
    }
  }
}
// [END iam_admin_v1_iam_query_auditable_services]