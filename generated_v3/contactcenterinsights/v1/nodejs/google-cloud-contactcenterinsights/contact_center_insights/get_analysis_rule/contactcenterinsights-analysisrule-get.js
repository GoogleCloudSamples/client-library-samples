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

// [START contactcenterinsights_v1_contactcenterinsights_analysisrule_get]

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Retrieves a specific analysis rule.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region or location ID (for example, 'us-central1').
 * @param {string} analysisRuleId - The server-generated ID of the analysis rule.
 */
async function getAnalysisRule(projectId, locationId, analysisRuleId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/analysisRules/${analysisRuleId}`;

    const [analysisRule] = await client.getAnalysisRule({name});

    console.log(`Retrieved analysis rule: ${analysisRule.name}`);
    return analysisRule;
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the resource exists and the ID is correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: GetAnalysisRule request failed for analysis rule ${analysisRuleId} in project ${projectId} and location ${locationId}: ${err.message}`
      );
    }
  }
}

// [END contactcenterinsights_v1_contactcenterinsights_analysisrule_get]

module.exports = { getAnalysisRule };