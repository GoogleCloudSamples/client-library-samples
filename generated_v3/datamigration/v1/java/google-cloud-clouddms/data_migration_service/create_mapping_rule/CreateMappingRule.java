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

// [START datamigration_v1_datamigrationservice_mappingrule_create]
import com.google.api.gax.rpc.AlreadyExistsException;
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.cloud.clouddms.v1.ConversionWorkspaceName;
import com.google.cloud.clouddms.v1.CreateMappingRuleRequest;
import com.google.cloud.clouddms.v1.DataMigrationServiceClient;
import com.google.cloud.clouddms.v1.DatabaseEntityType;
import com.google.cloud.clouddms.v1.MappingRule;
import com.google.cloud.clouddms.v1.MappingRuleFilter;
import com.google.cloud.clouddms.v1.SingleEntityRename;
import java.io.IOException;

public class CreateMappingRule {

  public static void main(String[] args) throws Exception {
    String mappingRuleId = "example-mapping-rule-id";
    String projectId = "example-project-id";
    String locationId = "example-location-id";
    String conversionWorkspaceId = "example-conversion-workspace-id";
    createMappingRule(mappingRuleId, projectId, locationId, conversionWorkspaceId);
  }

  public static void createMappingRule(
      String mappingRuleId, String projectId, String locationId, String conversionWorkspaceId)
      throws Exception {
    try (DataMigrationServiceClient client = DataMigrationServiceClient.create()) {
      String parent =
          ConversionWorkspaceName.of(projectId, locationId, conversionWorkspaceId).toString();

      MappingRuleFilter filter =
          MappingRuleFilter.newBuilder()
              .addEntities("src_table")
              .build();

      SingleEntityRename singleEntityRename =
          SingleEntityRename.newBuilder()
              .setNewName("dst_table")
              .build();

      MappingRule mappingRule =
          MappingRule.newBuilder()
              .setState(MappingRule.State.ENABLED)
              .setRuleOrder(1)
              .setRuleScope(DatabaseEntityType.DATABASE_ENTITY_TYPE_TABLE)
              .setFilter(filter)
              .setSingleEntityRename(singleEntityRename)
              .build();

      CreateMappingRuleRequest request =
          CreateMappingRuleRequest.newBuilder()
              .setParent(parent)
              .setMappingRuleId(mappingRuleId)
              .setMappingRule(mappingRule)
              .build();

      MappingRule response = client.createMappingRule(request);
      System.out.println("Created mapping rule: " + response.getName());
    } catch (AlreadyExistsException e) {
      System.err.println(
          "Error: Check that the mapping rule ID is unique within the conversion workspace: "
              + e.getMessage());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the conversion workspace exists and the project and location IDs are correct: "
              + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: CreateMappingRule request failed for mapping rule %s in workspace %s (project %s, location %s): %s",
              mappingRuleId, conversionWorkspaceId, projectId, locationId, e.getMessage()));
    } catch (IOException e) {
      System.err.println(
          String.format(
              "Error: Failed to initialize DataMigrationServiceClient for project %s: %s",
              projectId, e.getMessage()));
    }
  }
}
// [END datamigration_v1_datamigrationservice_mappingrule_create]