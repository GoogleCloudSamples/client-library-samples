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

// [START alloydb_v1_alloydbadmin_instances_batchcreate]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');

const client = new AlloyDBAdminClient();

/**
 * Batch creates AlloyDB instances in a cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The identifier of the parent AlloyDB cluster.
 */
async function batchCreateInstances(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const requests = {
      createInstanceRequests: [
        {
          parent,
          instanceId: 'example-instance-1',
          instance: {
            instanceType: 'PRIMARY',
            machineConfig: {
              cpuCount: 2,
            },
          },
        },
      ],
    };

    // Initiate the long-running operation to batch create instances
    const [operation] = await client.batchCreateInstances({
      parent,
      requests,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    console.log('Batch instances created successfully:');
    for (const instance of response.instances) {
      console.log(`Instance: ${instance.name}`);
      console.log(`  Instance Type: ${instance.instanceType}`);
      console.log(`  State: ${instance.state}`);
    }
  } catch (err) {
    console.error(
      `error: batchCreateInstances failed for project=${projectId}, location=${locationId}, cluster=${clusterId}, code=${err.code}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { batchCreateInstances };
// [END alloydb_v1_alloydbadmin_instances_batchcreate]