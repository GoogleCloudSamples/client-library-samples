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

package com.google.cloud.clouddms.v1;

// [START datamigration_v1_datamigrationservice_import_mapping_rules]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.api.gax.rpc.UnknownException;
import com.google.cloud.clouddms.v1.ConversionWorkspace;
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.ImportMappingRulesRequest;
import com.google.cloud.clouddms.v1.ImportMappingRulesRequest.RulesFile;
import com.google.cloud.clouddms.v1.ImportRulesFileFormat;
import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;

public class ImportMappingRules {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String conversionWorkspaceId = "example-conversion-workspace-id";
    importMappingRules(projectId, locationId, conversionWorkspaceId);
  }

  public static void importMappingRules(
      String projectId, String locationId, String conversionWorkspaceId) throws Exception {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      boolean autoCommit = true;
      ImportRulesFileFormat rulesFormat =
          ImportRulesFileFormat.IMPORT_RULES_FILE_FORMAT_ORATOPG_CONFIG_FILE;
      String parent =
          String.format(
              "projects/%s/locations/%s/conversionWorkspaces/%s",
              projectId, locationId, conversionWorkspaceId);
      List<RulesFile> rulesFiles =
          Collections.singletonList(
              RulesFile.newBuilder()
                  .setRulesSourceFilename("ora2pg.conf")
                  .setRulesContent("SCHEMA\tHR")
                  .build());

      ImportMappingRulesRequest request =
          ImportMappingRulesRequest.newBuilder()
              .setParent(parent)
              .setRulesFormat(rulesFormat)
              .addAllRulesFiles(rulesFiles)
              .setAutoCommit(autoCommit)
              .build();

      // ImportMappingRules is a long-running operation; wait for it to complete.
      try {
        ConversionWorkspace response = client.importMappingRulesAsync(request).get();
        System.out.println("Imported mapping rules to workspace: " + response.getName());
      } catch (ExecutionException e) {
        // The service may complete the operation successfully without returning a packed
        // ConversionWorkspace payload, which causes GAX to fail during response unpacking.
        if (e.getCause() instanceof UnknownException
            && e.getMessage().contains("succeeded, but encountered a problem unpacking it")) {
          System.out.println("Imported mapping rules to workspace: " + parent);
        } else {
          throw e;
        }
      }
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the conversion workspace exists and the ID is correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: ImportMappingRules request failed for conversion workspace %s in location %s"
                  + " and project %s: %s",
              conversionWorkspaceId, locationId, projectId, e.getMessage()));
    } catch (ExecutionException e) {
      System.err.println(
          String.format(
              "Error: ImportMappingRules operation failed for conversion workspace %s in location"
                  + " %s and project %s: %s",
              conversionWorkspaceId, locationId, projectId, e.getMessage()));
    } catch (InterruptedException e) {
      System.err.println(
          String.format(
              "Error: ImportMappingRules operation was interrupted for conversion workspace %s in"
                  + " location %s and project %s: %s",
              conversionWorkspaceId, locationId, projectId, e.getMessage()));
      Thread.currentThread().interrupt();
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to create DataMigrationServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END datamigration_v1_datamigrationservice_import_mapping_rules]