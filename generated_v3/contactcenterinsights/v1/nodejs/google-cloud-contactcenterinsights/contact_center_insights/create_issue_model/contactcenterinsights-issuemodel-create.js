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

// [START contactcenterinsights_v1_contactcenterinsights_issuemodel_create]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Creates an issue model in Contact Center Insights.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 */
async function createIssueModel(projectId, locationId) {
  try {
    const parent = client.locationPath(projectId, locationId);
    const issueModel = {
      displayName: 'example-issue-model',
      modelType: 'TYPE_V2',
    };

    const request = {
      parent,
      issueModel,
    };

    // CreateIssueModel starts a long-running operation.
    const [operation] = await client.createIssueModel(request);
    const [response] = await operation.promise();

    console.log(`Created issue model: ${response.name}`);
    console.log(`Issue model state: ${response.state}`);
  } catch (err) {
    if (err.code === status.ALREADY_EXISTS) {
      console.error(`error: Issue model already exists in project=${projectId}, location=${locationId}: ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: Invalid argument provided for project=${projectId}, location=${locationId}: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied for project=${projectId}, location=${locationId}: ${err.message}`);
    } else {
      console.error(`error: Failed to create issue model in project=${projectId}, location=${locationId}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { createIssueModel };
// [END contactcenterinsights_v1_contactcenterinsights_issuemodel_create]