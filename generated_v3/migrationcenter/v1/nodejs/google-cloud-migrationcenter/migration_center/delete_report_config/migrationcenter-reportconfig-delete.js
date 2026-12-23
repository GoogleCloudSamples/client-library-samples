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

// [START migrationcenter_v1_migrationcenter_reportconfig_delete]
'use strict';

const {MigrationCenterClient} = require('@google-cloud/migrationcenter');
const {status} = require('@grpc/grpc-js');

const client = new MigrationCenterClient();

/**
 * Use the deleteReportConfig method
 *
 * @param {string} projectId - The Google Cloud project ID.
 * @param {string} locationId - The Google Cloud location (region) ID.
 * @param {string} reportConfigId - The ID of the ReportConfig to delete. This is a caller-chosen identifier defined at creation or retrieved from existing resources.
 */
async function deleteReportConfig(projectId, locationId, reportConfigId) {
  try {
    const name = client.reportConfigPath(
      projectId,
      locationId,
      reportConfigId
    );

    const [operation] = await client.deleteReportConfig({name});
    await operation.promise();

    console.log(`Deleted report config: ${name}`);
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`Report config not found: ${err.message}`);
    } else if (err.code === status.ALREADY_EXISTS) {
      console.error(`Conflict encountered: ${err.message}`);
    } else {
      console.error(`Operation failed with code ${err.code}: ${err.message}`);
    }
    throw err;
  }
}

module.exports = { deleteReportConfig };
// [END migrationcenter_v1_migrationcenter_reportconfig_delete]