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

// [START migrationcenter_v1_migrationcenter_report_get]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');

const client = new MigrationCenterClient();

/**
 * Retrieves an existing Migration Center report.
 *
 * @param {string} projectId - The Google Cloud project ID hosting the Migration Center report.
 * @param {string} locationId - The Google Cloud region or location for the Migration Center resources.
 * @param {string} reportConfigId - The caller-specified identifier of the parent ReportConfig.
 * @param {string} reportId - The caller-specified identifier of the Report to retrieve.
 */
async function getReport(projectId, locationId, reportConfigId, reportId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/reportConfigs/${reportConfigId}/reports/${reportId}`;

    const request = {
      name,
    };

    const [report] = await client.getReport(request);

    console.log(`Resource ID: ${report.name}`);
    if (report.displayName) {
      console.log(`Display Name: ${report.displayName}`);
    }
    if (report.createTime && report.createTime.seconds !== undefined) {
      const createdAt = new Date(Number(report.createTime.seconds) * 1000).toISOString();
      console.log(`Creation Date: ${createdAt}`);
    }
    if (report.description) {
      console.log(`Description: ${report.description}`);
    }
    if (report.state !== undefined) {
      console.log(`State: ${report.state}`);
    }
    if (report.type !== undefined) {
      console.log(`Type: ${report.type}`);
    }
  } catch (err) {
    console.error(
      `error: failed to get report ${reportId} in reportConfig ${reportConfigId} (project=${projectId}, location=${locationId}): ${err.message}`
    );
    throw err;
  }
}

module.exports = { getReport };
// [END migrationcenter_v1_migrationcenter_report_get]