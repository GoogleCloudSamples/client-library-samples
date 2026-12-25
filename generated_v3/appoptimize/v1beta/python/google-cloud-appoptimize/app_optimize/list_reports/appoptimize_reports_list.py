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

# [START appoptimize_v1beta_appoptimize_reports_list]
import sys

import google.api_core.exceptions
from google.cloud import appoptimize_v1beta

client = appoptimize_v1beta.AppOptimizeClient()


def list_reports(project_id: str, location_id: str) -> None:
    """Lists AppOptimize reports in a specified location.

    Args:
        project_id: The Google Cloud project ID (for example, 'example-project-id').
        location_id: The Google Cloud location where the service is located (for example, 'global').
    """
    parent = f"projects/{project_id}/locations/{location_id}"

    request = appoptimize_v1beta.ListReportsRequest(
        parent=parent,
    )

    try:
        page_result = client.list_reports(request=request)
        report_count = 0
        for report in page_result:
            print(f"Report name: {report.name}")
            report_count += 1
        print(f"Listed {report_count} report(s) in {parent}.")
    except google.api_core.exceptions.GoogleAPICallError as error:
        print(
            f"error: failed to list reports for project_id={project_id} location_id={location_id}: {error}",
            file=sys.stderr,
        )
        raise
# [END appoptimize_v1beta_appoptimize_reports_list]