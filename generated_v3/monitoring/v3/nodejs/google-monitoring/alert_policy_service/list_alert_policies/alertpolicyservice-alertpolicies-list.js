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

// [START monitoring_v3_alertpolicyservice_alertpolicies_list]
'use strict';

const {AlertPolicyServiceClient} = require('@google-cloud/monitoring');
const {status} = require('@grpc/grpc-js');

const client = new AlertPolicyServiceClient();

/**
 * Use the listAlertPolicies method
 *
 * @param {string} projectId - The Google Cloud project ID whose alert policies are to be listed.
 */
async function listAlertPolicies(projectId) {
  try {
    const name = `projects/${projectId}`;
    const request = {
      name,
    };

    const [alertPolicies] = await client.listAlertPolicies(request);
    console.log(`Retrieved ${alertPolicies.length} alert policies for ${name}:`);

    for (const policy of alertPolicies) {
      console.log(`- Resource Name: ${policy.name}`);
      console.log(`  Display Name: ${policy.displayName}`);
      console.log(`  Enabled: ${policy.enabled?.value ?? policy.enabled}`);
    }
  } catch (err) {
    if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied accessing project ${projectId}: ${err.message}`);
    } else if (err.code === status.NOT_FOUND) {
      console.error(`error: Project resource not found for project ${projectId}: ${err.message}`);
    } else if (err.code !== undefined) {
      console.error(`error: API error (${err.code}) for project ${projectId}: ${err.message}`);
    } else {
      console.error(`error: Unexpected non-API error for project ${projectId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listAlertPolicies };
// [END monitoring_v3_alertpolicyservice_alertpolicies_list]