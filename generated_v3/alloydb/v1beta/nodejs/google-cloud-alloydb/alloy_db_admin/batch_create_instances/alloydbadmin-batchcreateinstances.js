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

// [START alloydb_v1beta_alloydbadmin_instances_batchcreate]
'use strict';

const {v1beta} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1beta.AlloyDBAdminClient();

/**
 * Batch-creates AlloyDB read pool instances in an existing cluster.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the AlloyDB cluster is located (for example, 'us-central1').
 * @param {string} clusterId - The ID of the existing AlloyDB cluster.
 */
async function batchCreateInstances(projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;

    // Define individual instances to keep request structure flat
    const machineConfig = {
      cpuCount: 2,
    };

    const readPoolConfig = {
      nodeCount: 1,
    };

    const firstRequest = {
      parent,
      instanceId: 'example-read-instance-1',
      instance: {
        instanceType: 'READ_POOL',
        machineConfig,
        readPoolConfig,
      },
    };

    const secondRequest = {
      parent,
      instanceId: 'example-read-instance-2',
      instance: {
        instanceType: 'READ_POOL',
        machineConfig,
        readPoolConfig,
      },
    };

    const requests = {
      createInstanceRequests: [firstRequest, secondRequest],
    };

    // Initiate long-running batch creation operation
    const [operation] = await client.batchCreateInstances({
      parent,
      requests,
    });

    // Wait for the long-running operation to complete
    const [response] = await operation.promise();

    if (response.instances) {
      for (const instance of response.instances) {
        console.log(`Created instance: ${instance.name}`);
        if (instance.displayName) {
          console.log(`Display Name: ${instance.displayName}`);
        }
        if (instance.createTime && instance.createTime.seconds) {
          console.log(`Creation Date: ${new Date(Number(instance.createTime.seconds) * 1000).toISOString()}`);
        }
        console.log(`Instance Type: ${instance.instanceType}`);
        console.log(`State: ${instance.state}`);
      }
    }
  } catch (err) {
    if (
      err.code === status.NOT_FOUND ||
      err.code === status.ALREADY_EXISTS ||
      err.code === status.INVALID_ARGUMENT
    ) {
      console.error(
        `error: failed to batch-create instances in project=${projectId}, location=${locationId}, cluster=${clusterId} (code=${err.code}): ${err.message}`
      );
    } else {
      console.error(
        `error: unexpected failure batch-creating instances in project=${projectId}, location=${locationId}, cluster=${clusterId}: ${err.message}`
      );
    }
    throw err;
  }
}

module.exports = { batchCreateInstances };
// [END alloydb_v1beta_alloydbadmin_instances_batchcreate]