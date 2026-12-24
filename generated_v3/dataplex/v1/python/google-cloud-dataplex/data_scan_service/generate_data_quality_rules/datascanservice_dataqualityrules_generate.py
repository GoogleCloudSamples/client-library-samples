# Copyright 2026 Google LLC
#
# Licensed under the Apache License, Version 2.0 (the "License");
# you may not use this file except in compliance with the License.
# You may obtain a copy of the License at
#
#     http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing, software
# distributed under the License is distributed on an "AS IS" BASIS,
# WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
# See the License for the specific language governing permissions and
# limitations under the License.

# [START dataplex_v1_datascanservice_generate_data_quality_rules]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataScanServiceClient()


def generate_data_quality_rules(
    project_id: str, location_id: str, data_scan_id: str
) -> None:
    """Generate recommended data quality rules from a profiling scan.

    Args:
        project_id: The Google Cloud project ID.
        location_id: The Google Cloud region of the DataScan (for example, 'us-central1').
        data_scan_id: The identifier of the DataScan that has run at least one successful data profiling job.
    """
    name = client.data_scan_path(project_id, location_id, data_scan_id)

    request = dataplex_v1.GenerateDataQualityRulesRequest(name=name)

    try:
        response = client.generate_data_quality_rules(request=request)
        print(f"Generated {len(response.rule)} rule(s) for scan: {name}")
        for rule in response.rule:
            print(f"Rule: {rule}")
    except google.api_core.exceptions.GoogleAPICallError as err:
        print(
            f"error: generate_data_quality_rules failed for project_id={project_id}, "
            f"location_id={location_id}, data_scan_id={data_scan_id}: {err}",
            file=sys.stderr,
        )
        raise
# [END dataplex_v1_datascanservice_generate_data_quality_rules]