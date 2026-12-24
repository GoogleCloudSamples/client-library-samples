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

// [START contactcenterinsights_v1_contactcenterinsights_analysisrule_delete]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Use the deleteAnalysisRule method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} analysisRuleId - The server-generated ID of the analysis rule to delete. Read this from an existing AnalysisRule resource (for example, via CreateAnalysisRule or ListAnalysisRules).
 */
async function deleteAnalysisRule(projectId, locationId, analysisRuleId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/analysisRules/${analysisRuleId}`;

    const request = {
      name,
    };

    await client.deleteAnalysisRule(request);
    console.log(`Deleted analysis rule: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Analysis rule not found: ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`Permission denied: ${err.message}`);
    } else {
      console.error(`Failed to delete analysis rule: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteAnalysisRule };
// [END contactcenterinsights_v1_contactcenterinsights_analysisrule_delete]