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

// [START serviceusage_v1beta1_serviceusage_consumeroverrides_list]
'use strict';

const {v1beta1} = require('@google-cloud/service-usage');

const client = new v1beta1.ServiceUsageClient();

/**
 * Lists consumer quota overrides for a specific quota limit.
 *
 * @param {string} projectId - The Google Cloud project identifier.
 * @param {string} serviceId - The service identifier (for example, compute.googleapis.com).
 * @param {string} consumerQuotaMetricId - The URL-encoded quota metric identifier (for example, compute.googleapis.com%2Fcpus).
 * @param {string} limitId - The URL-encoded quota limit identifier (for example, %2Fproject%2Fregion).
 */
async function listConsumerOverrides(projectId, serviceId, consumerQuotaMetricId, limitId) {
  try {
    const parent = `projects/${projectId}/services/${serviceId}/consumerQuotaMetrics/${consumerQuotaMetricId}/limits/${limitId}`;
    const request = {
      parent,
    };

    const [overrides] = await client.listConsumerOverrides(request);
    console.log(`Found ${overrides.length} consumer override(s) for ${parent}.`);
    for (const override of overrides) {
      console.log(`Override name: ${override.name}`);
      console.log(`Override value: ${override.overrideValue}`);
    }
  } catch (err) {
    console.error(
      `error: failed to list consumer overrides for project=${projectId}, service=${serviceId}, metric=${consumerQuotaMetricId}, limit=${limitId}: ${err.message}`
    );
    throw err;
  }
}

module.exports = { listConsumerOverrides };
// [END serviceusage_v1beta1_serviceusage_consumeroverrides_list]