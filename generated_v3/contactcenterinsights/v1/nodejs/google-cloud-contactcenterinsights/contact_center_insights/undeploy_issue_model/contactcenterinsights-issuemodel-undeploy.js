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

// [START contactcenterinsights_v1_contactcenterinsights_undeploy_issue_model]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Undeploys an issue model using the Contact Center Insights API.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} issueModelId - The server-generated ID of the deployed issue model to undeploy.
 */
async function undeployIssueModel(projectId, locationId, issueModelId) {
  try {
    const name = client.issueModelPath(projectId, locationId, issueModelId);

    const request = {
      name,
    };

    const [operation] = await client.undeployIssueModel(request);
    await operation.promise();

    console.log(`Undeployed issue model: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: Issue model not found (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: Issue model cannot be undeployed (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}): ${err.message}`);
    } else {
      console.error(`error: API error during undeploy (projectId=${projectId}, locationId=${locationId}, issueModelId=${issueModelId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { undeployIssueModel };
// [END contactcenterinsights_v1_contactcenterinsights_undeploy_issue_model]