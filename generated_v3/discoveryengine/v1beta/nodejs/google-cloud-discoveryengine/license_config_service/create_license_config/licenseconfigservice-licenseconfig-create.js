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

// [START discoveryengine_v1beta_licenseconfigservice_licenseconfig_create]

const {LicenseConfigServiceClient} = require('@google-cloud/discoveryengine');
const {status} = require('@grpc/grpc-js');

const client = new LicenseConfigServiceClient();

/**
 * Creates a license configuration in Google Cloud Discovery Engine.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region where the service is located (for example, 'global').
 * @param {string} licenseConfigId - The ID to use for the LicenseConfig, which becomes the final component of the resource name (for example, 'notebook_lm').
 */
async function createLicenseConfig(projectId, locationId, licenseConfigId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;
    const futureDate = new Date();
    futureDate.setUTCDate(futureDate.getUTCDate() + 1);

    const licenseConfig = {
      licenseCount: 15,
      subscriptionTier: 'SUBSCRIPTION_TIER_NOTEBOOK_LM',
      subscriptionTerm: 'SUBSCRIPTION_TERM_ONE_YEAR',
      startDate: {
        year: futureDate.getUTCFullYear(),
        month: futureDate.getUTCMonth() + 1,
        day: futureDate.getUTCDate(),
      },
    };

    const request = {
      parent,
      licenseConfig,
      licenseConfigId,
    };

    const [response] = await client.createLicenseConfig(request);
    console.log(`Created license config: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(
        `Error: Verify that the license configuration ID is unique or delete the existing configuration: ${err.message}`
      );
      return;
    }
    console.error(
      `Error: createLicenseConfig request failed for license config ${licenseConfigId} in project ${projectId} and location ${locationId}: ${err.message}`
    );
  }
}

// [END discoveryengine_v1beta_licenseconfigservice_licenseconfig_create]

module.exports = { createLicenseConfig };