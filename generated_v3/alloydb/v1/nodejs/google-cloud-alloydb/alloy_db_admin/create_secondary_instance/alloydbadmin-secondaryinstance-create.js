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

// [START alloydb_v1_alloydbadmin_secondaryinstance_create]
'use strict';

const {AlloyDBAdminClient} = require('@google-cloud/alloydb');
const {status} = require('@grpc/grpc-js');

const client = new AlloyDBAdminClient();

/**
 * Use the createSecondaryInstance method
 *
 * @param {string} instanceId - The caller-chosen ID of the secondary instance to create (for example, 'secondary-instance-1').
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the secondary AlloyDB cluster resides (for example, 'us-east1').
 * @param {string} clusterId - The ID of the secondary AlloyDB cluster hosting the instance.
 */
async function createSecondaryInstance(instanceId, projectId, locationId, clusterId) {
  try {
    const parent = client.clusterPath(projectId, locationId, clusterId);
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
    return response;
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Secondary instance ${instanceId} already exists: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Specified cluster or location was not found: ${err.message}`);
    } else if (err.code) {
      console.error(`Google API error code ${err.code}: ${err.message}`);
    } else {
      console.error('An unexpected error occurred:', err);
    }
    throw err;
  }
}

module.exports = { createSecondaryInstance };
// [END alloydb_v1_alloydbadmin_secondaryinstance_create]