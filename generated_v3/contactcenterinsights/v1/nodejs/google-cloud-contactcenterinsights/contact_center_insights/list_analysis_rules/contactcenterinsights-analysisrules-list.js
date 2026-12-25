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

// [START contactcenterinsights_v1_contactcenterinsights_analysisrules_list]

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Lists analysis rules in a given project and location.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 */
async function listAnalysisRules(projectId, locationId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}`;

    const [rules] = await client.listAnalysisRules({parent});

    for (const rule of rules) {
      console.log(`Analysis rule: ${rule.name}`);
      if (rule.displayName) {
        console.log(`  Display name: ${rule.displayName}`);
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(
        `Error: Check that the project and location exist and are correct: ${err.message}`
      );
    } else {
      console.error(
        `Error: ListAnalysisRules request failed for location ${locationId} in project ${projectId}: ${err.message}`
      );
    }
  }
}

// [END contactcenterinsights_v1_contactcenterinsights_analysisrules_list]

module.exports = { listAnalysisRules };