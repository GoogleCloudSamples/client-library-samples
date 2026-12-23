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

// [START contactcenterinsights_v1_contactcenterinsights_analysisrule_update]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Updates an existing analysis rule in Contact Center Insights.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location ID (for example, 'us-central1' or 'global').
 * @param {string} analysisRuleId - The server-generated ID of the analysis rule.
 */
async function updateAnalysisRule(projectId, locationId, analysisRuleId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/analysisRules/${analysisRuleId}`;

    const analysisRule = {
      name,
      displayName: 'Updated Analysis Rule',
    };

    const updateMask = {
      paths: ['display_name'],
    };

    const [response] = await client.updateAnalysisRule({
      analysisRule,
      updateMask,
    });

    console.log(`Updated analysis rule: ${response.name}`);
    console.log(`Display name: ${response.displayName}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: analysis rule not found (project=${projectId}, location=${locationId}, analysisRule=${analysisRuleId}): ${err.message}`);
    } else if (err.code === status.INVALID_ARGUMENT) {
      console.error(`error: invalid argument updating analysis rule (project=${projectId}, location=${locationId}, analysisRule=${analysisRuleId}): ${err.message}`);
    } else {
      console.error(`error: failed to update analysis rule (project=${projectId}, location=${locationId}, analysisRule=${analysisRuleId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { updateAnalysisRule };
// [END contactcenterinsights_v1_contactcenterinsights_analysisrule_update]