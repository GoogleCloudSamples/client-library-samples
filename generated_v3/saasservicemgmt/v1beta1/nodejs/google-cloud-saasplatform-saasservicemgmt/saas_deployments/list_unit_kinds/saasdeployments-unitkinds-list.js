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

// [START saasservicemgmt_v1beta1_saasdeployments_unitkinds_list]
'use strict';

const {SaasDeploymentsClient} = require('@google-cloud/saasservicemgmt');

const client = new SaasDeploymentsClient({fallback: true});

/**
 * Lists UnitKinds in the specified project and location.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the SaaS deployment resources.
 * @param {string} locationId - The Google Cloud location (region or global) where the UnitKinds reside.
 */
async function listUnitKinds(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const request = {
      parent,
    };

    const [unitKinds] = await client.listUnitKinds(request);
    for (const unitKind of unitKinds) {
      const createDate = unitKind.createTime && unitKind.createTime.seconds
        ? new Date(Number(unitKind.createTime.seconds) * 1000).toISOString()
        : 'N/A';
      console.log(
        `UnitKind: ${unitKind.name}, CreateTime: ${createDate}, Saas: ${unitKind.saas}, Uid: ${unitKind.uid}`
      );
    }
  } catch (err) {
    console.error(
      `error: failed to list unit kinds for project=${projectId}, location=${locationId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listUnitKinds };
// [END saasservicemgmt_v1beta1_saasdeployments_unitkinds_list]