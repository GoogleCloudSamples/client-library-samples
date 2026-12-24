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

// [START contactcenterinsights_v1_contactcenterinsights_issues_list]

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Lists issues for a Contact Center Insights issue model.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} issueModelId - The server-generated ID of the issue model.
 */
async function listIssues(projectId, locationId, issueModelId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/issueModels/${issueModelId}`;

    const [response] = await client.listIssues({parent});

    for (const issue of response.issues || []) {
      console.log(`Issue Name: ${issue.name}`);
      console.log(`Display Name: ${issue.displayName}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Verify that the issue model exists and the identifier is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListIssues request failed for issue model ${issueModelId} at location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END contactcenterinsights_v1_contactcenterinsights_issues_list]

module.exports = { listIssues };