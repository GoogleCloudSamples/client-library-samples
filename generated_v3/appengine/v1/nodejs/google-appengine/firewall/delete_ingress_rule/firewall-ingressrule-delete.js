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

// [START appengine_v1_firewall_ingressrule_delete]

const {FirewallClient} = require('@google-cloud/appengine-admin');
const {status} = require('@grpc/grpc-js');

const client = new FirewallClient();

/**
 * Use the deleteIngressRule method
 *
 * @param {string} projectId - The Google Cloud project ID of the App Engine application.
 * @param {string} ingressRuleId - The priority number or identifier of the firewall ingress rule to delete.
 */
async function deleteIngressRule(projectId, ingressRuleId) {
  try {
    const name = `apps/${projectId}/firewall/ingressRules/${ingressRuleId}`;
    const request = {
      name,
    };

    await client.deleteIngressRule(request);
    console.log(`Deleted firewall ingress rule: ${ingressRuleId}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: DeleteIngressRule request failed for rule ${ingressRuleId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END appengine_v1_firewall_ingressrule_delete]

module.exports = { deleteIngressRule };