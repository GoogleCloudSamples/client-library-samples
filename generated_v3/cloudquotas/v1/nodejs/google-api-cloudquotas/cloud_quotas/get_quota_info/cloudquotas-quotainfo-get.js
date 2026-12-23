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

// [START cloudquotas_v1_cloudquotas_quotainfo_get]

const {CloudQuotasClient} = require('@google-cloud/cloudquotas');
const {status} = require('@grpc/grpc-js');

const client = new CloudQuotasClient();

/**
 * Use the getQuotaInfo method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The resource location. Cloud Quotas requires 'global'.
 * @param {string} serviceId - The service identifier in which the quota is defined (for example, 'compute.googleapis.com').
 * @param {string} quotaInfoId - The server-generated ID of the quota, unique within the service (for example, 'CpusPerProjectPerRegion'). Read it from an existing QuotaInfo or list response.
 */
async function getQuotaInfo(projectId, locationId, serviceId, quotaInfoId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/services/${serviceId}/quotaInfos/${quotaInfoId}`;

    const [quotaInfo] = await client.getQuotaInfo({name});

    console.log(`Quota Info Name: ${quotaInfo.name}`);
    console.log(`Metric: ${quotaInfo.metric}`);
    console.log(`Container Type: ${quotaInfo.containerType}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the quota info exists and the IDs are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetQuotaInfo request failed for quota info ${quotaInfoId} in service ${serviceId}, location ${locationId}, and project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END cloudquotas_v1_cloudquotas_quotainfo_get]

module.exports = { getQuotaInfo };