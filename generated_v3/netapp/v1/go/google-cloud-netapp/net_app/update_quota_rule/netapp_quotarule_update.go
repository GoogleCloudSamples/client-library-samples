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

// [START netapp_v1_netapp_quotarule_update]

import (
	"context"
	"fmt"
	"io"

	netapp "cloud.google.com/go/netapp/apiv1"
	netapppb "cloud.google.com/go/netapp/apiv1/netapppb"
	"google.golang.org/protobuf/types/known/fieldmaskpb"
)

// updateQuotaRule updates an existing Cloud NetApp Volumes quota rule.
func updateQuotaRule(ctx context.Context, w io.Writer, projectID string, locationID string, volumeID string, quotaRuleID string) error {
	quotaRule := &netapppb.QuotaRule{
		Name:        fmt.Sprintf("projects/%s/locations/%s/volumes/%s/quotaRules/%s", projectID, locationID, volumeID, quotaRuleID),
		Description: "Updated description for quota rule",
	}
	updateMask := &fieldmaskpb.FieldMask{
		Paths: []string{"description"},
	}

	client, err := netapp.NewClient(ctx)
	if err != nil {
		return fmt.Errorf("NewClient failed: %w", err)
	}
	defer client.Close()

	req := &netapppb.UpdateQuotaRuleRequest{
		QuotaRule:  quotaRule,
		UpdateMask: updateMask,
	}

	op, err := client.UpdateQuotaRule(ctx, req)
	if err != nil {
		return fmt.Errorf("UpdateQuotaRule failed: %w", err)
	}

	resp, err := op.Wait(ctx)
	if err != nil {
		return fmt.Errorf("waiting for operation failed: %w", err)
	}

	fmt.Fprintf(w, "Updated quota rule: %s\n", resp.GetName())
	return nil
}

// [END netapp_v1_netapp_quotarule_update]