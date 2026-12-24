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

package com.google.cloud.retail.v2alpha;

// [START retail_v2alpha_projectservice_loggingconfig_update]
import com.google.api.gax.rpc.ApiException;
import com.google.cloud.retail.v2alpha.LoggingConfig;
import com.google.cloud.retail.v2alpha.ProjectServiceClient;
import com.google.protobuf.FieldMask;

public class UpdateLoggingConfig {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    updateLoggingConfig(projectId);
  }

  public static void updateLoggingConfig(String projectId) throws Exception {
    try (ProjectServiceClient client = ProjectServiceClient.create()) {
      LoggingConfig loggingConfig =
          LoggingConfig.newBuilder()
              .setName(String.format("projects/%s/loggingConfig", projectId))
              .setDefaultLogGenerationRule(
                  LoggingConfig.LogGenerationRule.newBuilder()
                      .setLoggingLevel(
                          LoggingConfig.LoggingLevel.LOG_WARNINGS_AND_ABOVE)
                      .build())
              .build();

      FieldMask updateMask =
          FieldMask.newBuilder().addPaths("default_log_generation_rule").build();

      LoggingConfig response = client.updateLoggingConfig(loggingConfig, updateMask);
      System.out.println("Updated logging config: " + response.getName());
    } catch (ApiException e) {
      System.err.println(
          "Error: UpdateLoggingConfig request failed for project "
              + projectId
              + ": "
              + e.getMessage());
    }
  }
}
// [END retail_v2alpha_projectservice_loggingconfig_update]