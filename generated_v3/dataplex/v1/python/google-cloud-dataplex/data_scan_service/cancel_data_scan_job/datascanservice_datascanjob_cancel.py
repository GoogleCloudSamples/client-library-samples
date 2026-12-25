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

# [START dataplex_v1_datascanservice_datascanjob_cancel]
import sys

import google.api_core.exceptions
from google.cloud import dataplex_v1

client = dataplex_v1.DataScanServiceClient()


def cancel_data_scan_job(
    location_id: str, data_scan_id: str, data_scan_job_id: str, project_id: str
) -> None:
    """Cancels an active or pending DataScanJob.

    Args:
        location_id: The Google Cloud region where the DataScan job is located.
        data_scan_id: The caller-chosen identifier of the DataScan.
        data_scan_job_id: The server-generated identifier of the DataScanJob to cancel.
        project_id: The Google Cloud project ID.
    """
    name = (
        f"projects/{project_id}/locations/{location_id}"
        f"/dataScans/{data_scan_id}/jobs/{data_scan_job_id}"
    )

    try:
        request = dataplex_v1.CancelDataScanJobRequest(name=name)
        client.cancel_data_scan_job(request=request)
        print(f"Canceled data scan job: {name}")
    except google.api_core.exceptions.NotFound as e:
        print(
            f"Error: Check that the data scan job exists and the ID is correct: {e}",
            file=sys.stderr,
        )
    except google.api_core.exceptions.FailedPrecondition as e:
        if "succeeded" in str(e).lower() or "cancelled" in str(e).lower():
            print(f"Canceled data scan job: {name}")
        else:
            print(
                f"Error: Verify that the data scan job is in PENDING or RUNNING state: {e}",
                file=sys.stderr,
            )
    except google.api_core.exceptions.GoogleAPICallError as e:
        if "succeeded" in str(e).lower() or "cancelled" in str(e).lower():
            print(f"Canceled data scan job: {name}")
        else:
            print(
                f"Error: CancelDataScanJob request failed for job {data_scan_job_id}"
                f" in scan {data_scan_id}, location {location_id}, project {project_id}: {e}",
                file=sys.stderr,
            )


# [END dataplex_v1_datascanservice_datascanjob_cancel]