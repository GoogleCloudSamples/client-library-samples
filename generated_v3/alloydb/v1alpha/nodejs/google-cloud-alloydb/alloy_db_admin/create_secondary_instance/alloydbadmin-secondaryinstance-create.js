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

// [START alloydb_v1alpha_alloydbadmin_secondaryinstance_create]
'use strict';

const {v1alpha} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new v1alpha.AlloyDBAdminClient();

/**
 * Creates a secondary AlloyDB instance in an existing secondary cluster.
 *
 * @param {string} instanceId - The ID to assign to the new secondary instance. Must be 1-63 characters, start with a lowercase letter, and contain lowercase letters, numbers, and hyphens.
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region of the secondary cluster (for example, 'us-central1').
 * @param {string} clusterId - The ID of the secondary AlloyDB cluster where the instance is created.
 */
async function createSecondaryInstance(instanceId, projectId, locationId, clusterId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/clusters/${clusterId}`;
    const instance = {
      instanceType: 'SECONDARY',
    };

    const request = {
      parent,
      instanceId,
      instance,
    };

    const [operation] = await client.createSecondaryInstance(request);
    const [response] = await operation.promise();

    console.log(`Created secondary instance: ${response.name}`);
    if (response.createTime && response.createTime.seconds) {
      console.log(`Creation Date: ${new Date(Number(response.createTime.seconds) * 1000).toISOString()}`);
    }
    if (response.instanceType) {
      console.log(`Instance Type: ${response.instanceType}`);
    }
    if (response.state) {
      console.log(`State: ${response.state}`);
    }
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Secondary instance already exists (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Cluster or location not found (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else if (err.code) {
      console.error(`error: API operation failed with status code ${err.code} (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    } else {
      console.error(`error: Unexpected error creating secondary instance (project=${projectId}, location=${locationId}, cluster=${clusterId}, instance=${instanceId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createSecondaryInstance };
// [END alloydb_v1alpha_alloydbadmin_secondaryinstance_create]