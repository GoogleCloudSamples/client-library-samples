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

'use strict';

// [START workloadmanager_v1_workloadmanager_rules_list]

const {WorkloadManagerClient} = require('@google-cloud/workloadmanager');
const {status} = require('@grpc/grpc-js');

const client = new WorkloadManagerClient();

/**
 * Lists Workload Manager rules for a specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'global' or 'us-central1').
 */
async function listRules(projectId, locationId) {
  const parent = `projects/${projectId}/locations/${locationId}`;

  try {
    const [response] = await client.listRules({parent});
    const rules = Array.isArray(response) ? response : (response?.rules || []);

    for (const rule of rules) {
      console.log(`Rule: ${rule.name}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListRules request failed for parent ${parent} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END workloadmanager_v1_workloadmanager_rules_list]

module.exports = { listRules };