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

// [START cloudquotas_v1_cloudquotas_quotapreference_create]

const {CloudQuotasClient} = require('@google-cloud/cloudquotas');
const {status} = require('@grpc/grpc-js');

const client = new CloudQuotasClient();

/**
 * Creates a quota preference for a specified quota in a Google Cloud project.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The geographic location. Cloud Quotas requires 'global'.
 * @param {string} quotaPreferenceId - The client-specified ID for the quota preference.
 */
async function createQuotaPreference(projectId, locationId, quotaPreferenceId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const quotaPreference = {
      service: 'compute.googleapis.com',
      quotaId: 'CPUS-per-project-region',
      quotaConfig: {
        preferredValue: 100,
      },
      dimensions: {
        region: 'us-west2',
      },
      justification: 'Scaling compute resources for workload demands',
    };

    const request = {
      parent,
      quotaPreferenceId,
      quotaPreference,
      ignoreSafetyChecks: [
        'QUOTA_DECREASE_PERCENTAGE_TOO_HIGH',
        'QUOTA_DECREASE_BELOW_USAGE',
      ],
    };

    const [response] = await client.createQuotaPreference(request);
    console.log(`Created quota preference: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Specify a unique quota preference ID: ${err.message}`
      );
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(
        `Error: Check that the quota preference parameters and dimensions are valid: ${err.message}`
      );
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(
        `Error: Verify that the quota preference meets safety requirements: ${err.message}`
      );
    } else {
      console.error(
        `Error: createQuotaPreference request failed for quota preference ${quotaPreferenceId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END cloudquotas_v1_cloudquotas_quotapreference_create]

module.exports = { createQuotaPreference };