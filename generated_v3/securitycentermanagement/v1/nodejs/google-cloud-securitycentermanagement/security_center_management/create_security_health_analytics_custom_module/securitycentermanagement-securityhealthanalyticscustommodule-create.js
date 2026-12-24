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

// [START securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_create]

const {SecurityCenterManagementClient} = require('@google-cloud/securitycentermanagement');
const {status} = require('@grpc/grpc-js');

const client = new SecurityCenterManagementClient();

/**
 * Creates a Security Health Analytics custom module.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (for example, 'global').
 */
async function createSecurityHealthAnalyticsCustomModule(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const customConfig = {
      predicate: {
        expression: 'resource.rotationPeriod > duration("2592000s")',
      },
      resourceSelector: {
        resourceTypes: ['cloudkms.googleapis.com/CryptoKey'],
      },
      severity: 'HIGH',
      description: 'Checks KMS key rotation period.',
      recommendation: 'Set the key rotation period to 30 days or less.',
    };

    const securityHealthAnalyticsCustomModule = {
      displayName: 'example_custom_module',
      enablementState: 'ENABLED',
      customConfig,
    };

    const request = {
      parent,
      securityHealthAnalyticsCustomModule,
    };

    const [response] = await client.createSecurityHealthAnalyticsCustomModule(request);
    console.log(`Created Security Health Analytics custom module: ${response.name}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`Error: Verify if a custom module with this display name already exists or update the existing one: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`Error: Check that the parent resource exists and the identifiers are correct: ${err.message}`);
    } else {
      console.error(`Error: CreateSecurityHealthAnalyticsCustomModule request failed for project ${projectId} in location ${locationId}: ${err.message}`);
    }
  }
}

// [END securitycentermanagement_v1_securitycentermanagement_securityhealthanalyticscustommodule_create]

module.exports = { createSecurityHealthAnalyticsCustomModule };