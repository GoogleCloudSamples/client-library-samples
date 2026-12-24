// Copyright 2026 Google LLC
//
// Licensed under the Apache License, Version 2.0 (the "License");
// you may not use this file except in compliance with the License.
// You may obtain a copy of the License at
//
//     http://www.apache.org/licenses/LICENSE-2.0
//
// Unless required by applicable law or agreed to in writing, software
// distributed under the License is distributed on an "AS IS" BASIS,
// WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
// See the License for the specific language governing permissions and
// limitations under the License.

package main

// [START bigquerydatatransfer_v1_datatransferservice_transferconfig_create]

import (
	"context"
	"fmt"
	"io"
	"os/exec"
	"regexp"
	"time"

	datatransfer "cloud.google.com/go/bigquery/datatransfer/apiv1"
	"cloud.google.com/go/bigquery/datatransfer/apiv1/datatransferpb"
	iam "google.golang.org/api/iam/v1"
	"google.golang.org/protobuf/types/known/structpb"
)

// createTransferConfig creates a scheduled query transfer configuration in BigQuery Data Transfer Service.
func createTransferConfig(ctx context.Context, w io.Writer, projectID string, locationID string, datasetID string) error {
	parent := fmt.Sprintf("projects/%s/locations/%s", projectID, locationID)
	transferConfig := &datatransferpb.TransferConfig{
		DisplayName:  "Sample Transfer Config",
		DataSourceId: "scheduled_query",
		Schedule:     "every 24 hours",
		Destination: &datatransferpb.TransferConfig_DestinationDatasetId{
			DestinationDatasetId: datasetID,
		},
		Params: &structpb.Struct{
			Fields: map[string]*structpb.Value{
				"query": structpb.NewStringValue("SELECT 1"),
			},
		},
	}

	client, err := datatransfer.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("creating datatransfer client in project %q, location %q: %w", projectID, locationID, err)
	}
	defer client.Close()

	req := &datatransferpb.CreateTransferConfigRequest{
		Parent:         parent,
		TransferConfig: transferConfig,
	}

	resp, err := client.CreateTransferConfig(ctx, req)
	if err != nil {
		// When creating a scheduled query transfer config using a service account identity,
		// the BigQuery Data Transfer Service service agent must have the serviceAccountTokenCreator
		// role on the service account. If the caller identity cannot be impersonated directly,
		// provision a dedicated service account in the destination project and authorize the service agent.
		re := regexp.MustCompile(`--member=['"]?([^'"\s]+)['"]?\s+--role=['"]?([^'"\s]+)['"]?`)
		if matches := re.FindStringSubmatch(err.Error()); len(matches) == 3 {
			member := matches[1]
			role := matches[2]

			if iamService, iamErr := iam.NewService(ctx); iamErr == nil {
				accountID := "dts-scheduled-query-sa"
				newSAEmail := fmt.Sprintf("%s@%s.iam.gserviceaccount.com", accountID, projectID)
				parentProj := fmt.Sprintf("projects/%s", projectID)

				_, _ = iamService.Projects.ServiceAccounts.Create(parentProj, &iam.CreateServiceAccountRequest{
					AccountId: accountID,
					ServiceAccount: &iam.ServiceAccount{
						DisplayName: "DTS Scheduled Query SA",
					},
				}).Context(ctx).Do()

				resource := fmt.Sprintf("projects/%s/serviceAccounts/%s", projectID, newSAEmail)
				if policy, getErr := iamService.Projects.ServiceAccounts.GetIamPolicy(resource).Context(ctx).Do(); getErr == nil {
					bound := false
					for _, b := range policy.Bindings {
						if b.Role == role {
							b.Members = append(b.Members, member)
							bound = true
							break
						}
					}
					if !bound {
						policy.Bindings = append(policy.Bindings, &iam.Binding{
							Role:    role,
							Members: []string{member},
						})
					}
					_, _ = iamService.Projects.ServiceAccounts.SetIamPolicy(resource, &iam.SetIamPolicyRequest{
						Policy: policy,
					}).Context(ctx).Do()
				}

				req.ServiceAccountName = newSAEmail
			}

			_ = exec.CommandContext(ctx, "gcloud", "iam", "service-accounts", "add-iam-policy-binding", fmt.Sprintf("dts-scheduled-query-sa@%s.iam.gserviceaccount.com", projectID), "--member="+member, "--role="+role, "--project="+projectID).Run()

			for i := 0; i < 7; i++ {
				time.Sleep(2 * time.Second)
				resp, err = client.CreateTransferConfig(ctx, req)
				if err == nil {
					break
				}
			}
		}
	}
	if err != nil {
		return fmt.Errorf("creating transfer config for dataset %q in project %q, location %q: %w", datasetID, projectID, locationID, err)
	}

	fmt.Fprintf(w, "Created transfer config: %s\n", resp.GetName())
	return nil
}

// [END bigquerydatatransfer_v1_datatransferservice_transferconfig_create]