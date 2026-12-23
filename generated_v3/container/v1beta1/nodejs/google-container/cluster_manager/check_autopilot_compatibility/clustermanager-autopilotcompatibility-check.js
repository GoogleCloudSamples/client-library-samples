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

// [START container_v1beta1_clustermanager_check_autopilot_compatibility]
'use strict';

const {ClusterManagerClient} = require('@google-cloud/container').v1beta1;

const client = new ClusterManagerClient();

/**
 * Checks an existing GKE cluster for Autopilot compatibility.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or zone where the cluster is located (for example, 'us-central1' or 'us-central1-a').
 * @param {string} clusterId - The identifier of the target GKE cluster.
 */
async function checkAutopilotCompatibility(projectId, locationId, clusterId) {
  const name = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

  try {
    const request = {
      name,
    };

    const [response] = await client.checkAutopilotCompatibility(request);

    console.log(`Compatibility summary: ${response.summary}`);
    if (response.issues && response.issues.length > 0) {
      console.log(`Detected ${response.issues.length} compatibility issue(s):`);
      for (const issue of response.issues) {
        console.log(`- (${issue.incompatibilityType}) ${issue.constraintType}: ${issue.description}`);
      }
    } else {
      console.log('No compatibility issues found.');
    }
  } catch (err) {
    console.error(`error: failed to check Autopilot compatibility for project=${projectId} location=${locationId} cluster=${clusterId} (code=${err.code}): ${err.message}`);
    throw err;
  }
}

module.exports = { checkAutopilotCompatibility };
// [END container_v1beta1_clustermanager_check_autopilot_compatibility]