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

package com.google.cloud.sqladmin.v1beta4;

// [START sqladmin_v1beta4_sqlinstancesservice_truncate_log]
import com.google.cloud.sql.v1beta4.InstancesTruncateLogRequest;
import com.google.cloud.sql.v1beta4.Operation;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceClient;
import com.google.cloud.sql.v1beta4.SqlInstancesServiceSettings;
import com.google.cloud.sql.v1beta4.SqlInstancesTruncateLogRequest;
import com.google.cloud.sql.v1beta4.TruncateLogContext;

public class TruncateLog {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String instanceId = "example-instance-id";
    truncateLog(projectId, instanceId);
  }

  public static void truncateLog(String projectId, String instanceId) throws Exception {
    try (SqlInstancesServiceClient client =
        SqlInstancesServiceClient.create(
            SqlInstancesServiceSettings.newHttpJsonBuilder().build())) {
      InstancesTruncateLogRequest body =
          InstancesTruncateLogRequest.newBuilder()
              .setTruncateLogContext(
                  TruncateLogContext.newBuilder()
                      .setLogType("MYSQL_GENERAL_TABLE")
                      .build())
              .build();

      SqlInstancesTruncateLogRequest request =
          SqlInstancesTruncateLogRequest.newBuilder()
              .setProject(projectId)
              .setInstance(instanceId)
              .setBody(body)
              .build();

      Operation response = client.truncateLog(request);
      System.out.printf("Log truncation operation started: %s%n", response.getName());
      System.out.printf("Operation status: %s%n", response.getStatus());
    }
  }
}
// [END sqladmin_v1beta4_sqlinstancesservice_truncate_log]