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

// [START contactcenterinsights_v1_contactcenterinsights_calculate_issue_model_stats]

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Use the calculateIssueModelStats method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID.
 * @param {string} issueModelId - The server-generated ID of the existing issue model.
 */
async function calculateIssueModelStats(projectId, locationId, issueModelId) {
  try {
    const issueModel = client.issueModelPath(
      projectId,
      locationId,
      issueModelId
    );

    const request = {
      issueModel,
    };

    const [response] = await client.calculateIssueModelStats(request);

    console.log(
      `Analyzed conversations count: ${response.currentStats?.analyzedConversationsCount}`
    );
    console.log(
      `Unclassified conversations count: ${response.currentStats?.unclassifiedConversationsCount}`
    );
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: CalculateIssueModelStats request failed for issue model ${issueModelId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END contactcenterinsights_v1_contactcenterinsights_calculate_issue_model_stats]

module.exports = { calculateIssueModelStats };