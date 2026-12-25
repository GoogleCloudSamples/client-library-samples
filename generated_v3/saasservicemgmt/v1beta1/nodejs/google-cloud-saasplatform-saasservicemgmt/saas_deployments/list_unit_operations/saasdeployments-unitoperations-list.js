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

// [START saasservicemgmt_v1beta1_saasdeployments_unitoperations_list]
'use strict';

const {SaasDeploymentsClient} = require('@google-cloud/saasservicemgmt');
const {status} = require('@grpc/grpc-js');

const client = new SaasDeploymentsClient();

/**
 * Lists SaaS deployment unit operations for a project and location.
 *
 * @param {string} projectId - The Google Cloud project ID where the SaaS deployment resources reside.
 * @param {string} locationId - The Google Cloud location ID where the SaaS deployment is managed (for example, 'global').
 */
async function listUnitOperations(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [operations] = await client.listUnitOperations(request);
    console.log(`Found ${operations.length} unit operation(s).`);
    for (const operation of operations) {
      console.log(`Unit operation: ${operation.name}`);
      if (operation.createTime && operation.createTime.seconds) {
        console.log(`  Create time: ${new Date(Number(operation.createTime.seconds) * 1000).toISOString()}`);
      }
      if (operation.state !== undefined) {
        console.log(`  State: ${operation.state}`);
      }
      if (operation.unit) {
        console.log(`  Unit: ${operation.unit}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Resource not found for project ${projectId} in location ${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project ${projectId} in location ${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument for project ${projectId} in location ${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to list unit operations for project ${projectId} in location ${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listUnitOperations };
// [END saasservicemgmt_v1beta1_saasdeployments_unitoperations_list]