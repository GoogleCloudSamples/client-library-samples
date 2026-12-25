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

// [START bigtable_v2_bigtableinstanceadmin_iampolicy_get]

const {BigtableInstanceAdminClient} = require('@google-cloud/bigtable').v2;
const {status} = require('@grpc/grpc-js');

const client = new BigtableInstanceAdminClient();

/**
 * Retrieves the IAM policy for a Cloud Bigtable instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} instanceId - The caller-chosen ID of the Cloud Bigtable instance.
 */
async function getIamPolicy(projectId, instanceId) {
  try {
    const resource = `projects/${projectId}/instances/${instanceId}`;

    const [policy] = await client.getIamPolicy({resource});

    console.log(`Retrieved IAM policy for instance: ${resource}`);
    if (!policy.bindings || policy.bindings.length === 0) {
      console.log('No bindings present in the IAM policy.');
      return;
    }

    for (const binding of policy.bindings) {
      console.log(`Role: ${binding.role}`);
      for (const member of binding.members || []) {
        console.log(`  Member: ${member}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetIamPolicy request failed for instance ${instanceId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END bigtable_v2_bigtableinstanceadmin_iampolicy_get]

module.exports = { getIamPolicy };