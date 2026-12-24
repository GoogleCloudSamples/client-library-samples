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

// [START alloydb_v1alpha_alloydbadmin_instances_batchcreate]
'use strict';

const {v1alpha} = require('@google-cloud/alloydb');

const client = new v1alpha.AlloyDBAdminClient();

/**
 * Batch creates AlloyDB instances in an existing cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located.
 * @param {string} clusterId - The ID of the existing AlloyDB cluster.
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
            instanceType: 'READ_POOL',
            machineConfig: {
              cpuCount: 2,
            },
            readPoolConfig: {
              nodeCount: 1,
            },
          },
        },
      ],
    };

    const [operation] = await client.batchCreateInstances({
      parent,
      requests,
    });

    const [response] = await operation.promise();

    for (const instance of response.instances) {
      console.log(`Creation Date: ${instance.createTime?.seconds || 'N/A'}`);
      console.log(`Display Name: ${instance.displayName || 'N/A'}`);
      console.log(`Instance Type: ${instance.instanceType}`);
      console.log(`Resource ID: ${instance.name}`);
      console.log(`State: ${instance.state}`);
    }
  } catch (err) {
    console.error(
      `error: batchCreateInstances failed for projectId=${projectId}, locationId=${locationId}, clusterId=${clusterId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { batchCreateInstances };
// [END alloydb_v1alpha_alloydbadmin_instances_batchcreate]