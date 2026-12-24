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

// [START monitoring_v3_alertpolicyservice_alertpolicy_get]

const {AlertPolicyServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new AlertPolicyServiceClient();

/**
 * Use the getAlertPolicy method
 *
 * @param {string} alertPolicyId - The server-generated ID of the alerting policy to retrieve.
 * @param {string} projectId - The identifier of the Google Cloud project.
 */
async function getAlertPolicy(alertPolicyId, projectId) {
  try {
    const name = `projects/${projectId}/alertPolicies/${alertPolicyId}`;

    const [alertPolicy] = await client.getAlertPolicy({name});

    console.log(`Alert policy retrieved: ${alertPolicy.name}`);
    console.log(`Display name: ${alertPolicy.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetAlertPolicy request failed for alert policy ${alertPolicyId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END monitoring_v3_alertpolicyservice_alertpolicy_get]

module.exports = { getAlertPolicy };