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

package com.google.cloud.bigtable.v2;

// [START bigtable_v2_bigtabletableadmin_authorizedviews_list]
import com.google.bigtable.admin.v2.AuthorizedView;
import com.google.bigtable.admin.v2.ListAuthorizedViewsRequest;
import com.google.cloud.bigtable.admin.v2.BaseBigtableTableAdminClient;
import com.google.cloud.bigtable.admin.v2.BigtableTableAdminClient;
import java.io.IOException;

public class ListAuthorizedViews {

  public static void main(String[] args) throws IOException {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    String tableId = "example-table-id";
    listAuthorizedViews(projectId, instanceId, tableId);
  }

  public static void listAuthorizedViews(String projectId, String instanceId, String tableId)
      throws IOException {
    try (BigtableTableAdminClient tableAdminClient =
        BigtableTableAdminClient.create(projectId, instanceId)) {
      BaseBigtableTableAdminClient client = tableAdminClient.getBaseClient();
      String parent =
          String.format("projects/%s/instances/%s/tables/%s", projectId, instanceId, tableId);

      ListAuthorizedViewsRequest request =
          ListAuthorizedViewsRequest.newBuilder().setParent(parent).build();

      for (AuthorizedView authorizedView : client.listAuthorizedViews(request).iterateAll()) {
        System.out.println("Authorized view: " + authorizedView.getName());
      }
    }
  }
}
// [END bigtable_v2_bigtabletableadmin_authorizedviews_list]