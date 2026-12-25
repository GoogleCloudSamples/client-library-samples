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

// [START appengine_v1_firewall_ingressrules_list]

const {FirewallClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new FirewallClient();

/**
 * Use the listIngressRules method
 *
 * @param {string} projectId - The Google Cloud project ID corresponding to the App Engine application.
 */
async function listIngressRules(projectId) {
  try {
    const parent = `apps/${projectId}`;
    const request = {
      parent,
    };

    const [rules] = await client.listIngressRules(request);

    for (const rule of rules) {
      console.log(
        `Rule priority: ${rule.priority}, action: ${rule.action}, source range: ${rule.sourceRange}`
      );
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the application exists and the project ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListIngressRules request failed for application apps/${projectId}: ${err.message}`
      );
    }
  }
}

// [END appengine_v1_firewall_ingressrules_list]

module.exports = { listIngressRules };