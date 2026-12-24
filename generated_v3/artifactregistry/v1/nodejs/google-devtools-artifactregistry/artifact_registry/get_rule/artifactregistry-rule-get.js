/**
 * Copyright 2026 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

// [START artifactregistry_v1_artifactregistry_rule_get]
'use strict';

const {ArtifactRegistryClient} = require('@google-cloud/artifact-registry');
const {status} = require('@grpc/grpc-js');

const client = new ArtifactRegistryClient();

/**
 * Retrieves an Artifact Registry rule.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location of the repository (for example, 'us-central1').
 * @param {string} repositoryId - The ID of the repository containing the rule.
 * @param {string} ruleId - The ID of the rule to retrieve.
 */
async function getRule(projectId, locationId, repositoryId, ruleId) {
  const name = `projects/${projectId}/locations/${locationId}/repositories/${repositoryId}/rules/${ruleId}`;

  try {
    const request = {
      name,
    };

    const [rule] = await client.getRule(request);
    console.log(`Rule name: ${rule.name}`);
    console.log(`Action: ${rule.action}`);
    return rule;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Rule not found at ${name}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied accessing ${name}`);
    } else {
      console.error(`Failed to retrieve rule: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { getRule };
// [END artifactregistry_v1_artifactregistry_rule_get]