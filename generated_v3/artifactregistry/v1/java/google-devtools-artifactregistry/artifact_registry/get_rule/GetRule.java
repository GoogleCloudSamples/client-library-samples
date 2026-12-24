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

package com.google.devtools.artifactregistry.v1;

// [START artifactregistry_v1_artifactregistry_rule_get]
import com.google.api.gax.rpc.ApiException;
import com.google.api.gax.rpc.NotFoundException;
import com.google.devtools.artifactregistry.v1.ArtifactRegistryClient;
import com.google.devtools.artifactregistry.v1.GetRuleRequest;
import com.google.devtools.artifactregistry.v1.Rule;
import com.google.devtools.artifactregistry.v1.RuleName;
import java.io.IOException;

public class GetRule {

  public static void main(String[] args) throws Exception {
    String projectId = "example-project_id";
    String locationId = "example-location_id";
    String repositoryId = "example-repository_id";
    String ruleId = "example-rule_id";
    getRule(projectId, locationId, repositoryId, ruleId);
  }

  public static void getRule(
      String projectId, String locationId, String repositoryId, String ruleId) throws Exception {
    try (ArtifactRegistryClient client = ArtifactRegistryClient.create()) {
      String name = RuleName.of(projectId, locationId, repositoryId, ruleId).toString();

      GetRuleRequest request = GetRuleRequest.newBuilder().setName(name).build();

      Rule response = client.getRule(request);
      System.out.println("Rule retrieved: " + response.getName());
      System.out.println("Action: " + response.getAction());
    } catch (NotFoundException e) {
      System.err.println(
          "Error: Check that the rule exists and the rule ID is correct: " + e.getMessage());
    } catch (ApiException e) {
      System.err.println(
          String.format(
              "Error: GetRule request failed for rule %s in repository %s, location %s, project %s: %s",
              ruleId, repositoryId, locationId, projectId, e.getMessage()));
    } catch (IOException e) {
      System.err.println("Error: Failed to initialize ArtifactRegistryClient: " + e.getMessage());
    }
  }
}
// [END artifactregistry_v1_artifactregistry_rule_get]