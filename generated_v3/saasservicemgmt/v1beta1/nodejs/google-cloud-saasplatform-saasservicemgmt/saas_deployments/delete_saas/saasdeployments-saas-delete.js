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

// [START saasservicemgmt_v1beta1_saasdeployments_saas_delete]
'use strict';

const {SaasDeploymentsClient} = require('@google-cloud/saasservicemgmt');
const {status} = require('@grpc/grpc-js');

const client = new SaasDeploymentsClient();

/**
 * Delete a SaaS instance.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID.
 * @param {string} saasId - The identifier of the SaaS instance to delete.
 */
async function deleteSaas(projectId, locationId, saasId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/saas/${saasId}`;

    await client.deleteSaas({name});
    console.log(`Deleted SaaS instance: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: SaaS instance not found (project=${projectId}, location=${locationId}, saas=${saasId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied (project=${projectId}, location=${locationId}, saas=${saasId}): ${err.message}`);
    } else {
      console.error(`error: Failed to delete SaaS instance (project=${projectId}, location=${locationId}, saas=${saasId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteSaas };
// [END saasservicemgmt_v1beta1_saasdeployments_saas_delete]