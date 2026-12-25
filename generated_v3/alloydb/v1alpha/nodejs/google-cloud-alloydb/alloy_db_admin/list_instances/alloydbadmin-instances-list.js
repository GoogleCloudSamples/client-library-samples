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

// [START alloydb_v1alpha_alloydbadmin_instances_list]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb').v1alpha;

const client = new AlloyDBAdminClient();

/**
 * Lists AlloyDB instances in a cluster.
 *
 * @param {string} projectId - The Google Cloud project ID (for example, 'example-project-id').
 * @param {string} locationId - The Google Cloud region (for example, 'us-central1') where the AlloyDB cluster resides.
 * @param {string} clusterId - The caller-chosen ID of the AlloyDB cluster whose instances are listed (for example, 'example-cluster').
 */
async function listInstances(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const request = {
      parent,
    };

    const [instances] = await client.listInstances(request);
    for (const instance of instances) {
      console.log(`Instance: ${instance.name}`);
      console.log(`  State: ${instance.state}`);
      console.log(`  Instance Type: ${instance.instanceType}`);
    }
  } catch (err) {
    console.error(
      `error: listInstances failed for projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listInstances };
// [END alloydb_v1alpha_alloydbadmin_instances_list]