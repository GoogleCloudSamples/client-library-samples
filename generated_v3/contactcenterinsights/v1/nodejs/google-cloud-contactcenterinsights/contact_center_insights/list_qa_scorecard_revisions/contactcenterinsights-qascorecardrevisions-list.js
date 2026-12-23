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

// [START contactcenterinsights_v1_contactcenterinsights_qascorecardrevisions_list]
'use strict';

const {ContactCenterInsightsClient} = require('@google-cloud/contact-center-insights');
const {status} = require('@grpc/grpc-js');

const client = new ContactCenterInsightsClient();

/**
 * Lists QA scorecard revisions for a specified QA scorecard in Contact Center Insights.
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud region ID (for example, 'us-central1').
 * @param {string} qaScorecardId - The ID of the QA scorecard to list revisions for.
 */
async function listQaScorecardRevisions(projectId, locationId, qaScorecardId) {
  try {
    const parent = `projects/${projectId}/locations/${locationId}/qaScorecards/${qaScorecardId}`;

    const request = {
      parent,
    };

    const [revisions] = await client.listQaScorecardRevisions(request);

    console.log(`Retrieved ${revisions.length} revision(s) for scorecard: ${qaScorecardId}`);
    for (const revision of revisions) {
      const displayName = (revision.snapshot && revision.snapshot.displayName) || 'N/A';
      const createTime = revision.createTime ? revision.createTime.seconds : 'N/A';
      console.log(`- Resource ID: ${revision.name}`);
      console.log(`  Display Name: ${displayName}`);
      console.log(`  Creation Date: ${createTime}`);
      console.log(`  State: ${revision.state || 'N/A'}`);
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: QA scorecard resource not found (projectId=${projectId}, locationId=${locationId}, qaScorecardId=${qaScorecardId}): ${err.message}`);
    } else if (err.code === status.PERMISSION_DENIED) {
      console.error(`error: Permission denied while accessing QA scorecard revisions (projectId=${projectId}, locationId=${locationId}, qaScorecardId=${qaScorecardId}): ${err.message}`);
    } else {
      console.error(`error: API operation failed with status code ${err.code} (projectId=${projectId}, locationId=${locationId}, qaScorecardId=${qaScorecardId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { listQaScorecardRevisions };
// [END contactcenterinsights_v1_contactcenterinsights_qascorecardrevisions_list]