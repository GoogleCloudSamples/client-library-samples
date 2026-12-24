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

// [START dataplex_v1_datascanservice_generate_data_quality_rules]
'use strict';

const {DataScanServiceClient} = require('@google-cloud/dataplex');
const {status} = require('@grpc/grpc-js');

const client = new DataScanServiceClient();

/**
 * Generates recommended data quality rules based on the results of a data profiling scan.
 *
 * @param {string} projectId - The Google Cloud project ID where the DataScan resides.
 * @param {string} locationId - The Google Cloud region where the DataScan is located.
 * @param {string} dataScanId - The identifier of the data profiling scan with at least one completed profiling job.
 */
async function generateDataQualityRules(projectId, locationId, dataScanId) {
  try {
    const name = `projects/${projectId}/locations/${locationId}/dataScans/${dataScanId}`;
    const request = {
      name,
    };

    const [response] = await client.generateDataQualityRules(request);
    console.log(`Generated ${response.rule ? response.rule.length : 0} data quality rules.`);
    if (response.rule) {
      for (const rule of response.rule) {
        console.log(JSON.stringify(rule));
      }
    }
  } catch (err) {
    if (err.code === status.NOT_FOUND) {
      console.error(`error: DataScan resource not found (project=${projectId}, location=${locationId}, dataScan=${dataScanId}): ${err.message}`);
    } else if (err.code === status.FAILED_PRECONDITION) {
      console.error(`error: DataScan has no completed profile job (project=${projectId}, location=${locationId}, dataScan=${dataScanId}): ${err.message}`);
    } else {
      console.error(`error: RPC failed with code ${err.code} (project=${projectId}, location=${locationId}, dataScan=${dataScanId}): ${err.message}`);
    }
    throw err;
  }
}

module.exports = { generateDataQualityRules };
// [END dataplex_v1_datascanservice_generate_data_quality_rules]